# LenSymphony - A simple music synthesizer library developed in Lens

This project provides a *Java* library for representing and synthesizing
musical pieces.
It allows users to define musical notes, silences, and staffs, and to
synthesize the sound of a complete musical piece using virtual instruments.

## Overview

This library is composed of the following classes:

```plantuml
@startuml
hide empty members

' -------------------- '
' Note representations '
' -------------------- '

enum NoteValue {
    + {static} WHOLE
    + {static} HALF
    + {static} QUARTER
    + {static} EIGHTH
    + {static} SIXTEENTH
    + {static} THIRTY_SECOND
    + {static} SIXTY_FOURTH
    + {static} ONE_HUNDRED_TWENTY_EIGHTH
    + {static} TWO_HUNDRED_FIFTY_SIXTH
    - fractionOfWhole: double
    - type: String

    ~ NoteValue(fractionOfWhole: double, type: String)
    + duration(tempo: int): int
    + {static} fromString(type: String): NoteValue
}

enum PitchClass {
    + {static} C
    + {static} C_SHARP_D_FLAT
    + {static} D
    + {static} D_SHARP_E_FLAT
    + {static} E
    + {static} F
    + {static} F_SHARP_G_FLAT
    + {static} G
    + {static} G_SHARP_A_FLAT
    + {static} A
    + {static} A_SHARP_B_FLAT
    + {static} B

    + {static} fromName(name: String): PitchClass
}

class NotePitch {
    - {static} NB_OCTAVES: int
    - {static} NOTE_PITCHES: Map<PitchClass, NotePitch[]>
    - pitchClass: PitchClass
    - octave: int
    - frequency: double

    - NotePitch(pitchClass: PitchClass, octave: int, frequency: double)
    + {static} of(pitchClass: PitchClass, octave: int): NotePitch
    + {static} of(pitchClass: PitchClass, octave: int, alteration: int): NotePitch
    + alter(alteration: int): NotePitch
    + flat(): NotePitch
    + sharp(): NotePitch
    + frequency(): double
}

interface Note {
    + {abstract} getFrequency(): double
    + {abstract} getDuration(tempo: int): int
}

interface AbstractNoteFactory {
    + {abstract} createRest(value: NoteValue): Note
    + {abstract} createNote(pitch: NotePitch, value: NoteValue): Note
    + {abstract} createDottedNote(note: Note): Note
    + {abstract} createFermataOn(note: Note): Note
    + {abstract} createTiedNotes(notes: Note[]): Note
    + {abstract} createTiedNotesFromList(notes: List<Note>): Note
}

NotePitch o-- PitchClass
AbstractNoteFactory --> Note : << creates >>

' ------- '
' Parsing '
' ------- '

class MusicXMLSaxParser {
    + MusicXMLSaxParser(noteFactory: AbstractNoteFactory)
    + getTempo(): int
    + getParts(): Map<String,List<Note>>
    + getNotes(partId: String): List<Note>
}

MusicXMLSaxParser --> AbstractNoteFactory : << uses >>

' --------------- '
' Sound synthesis '
' --------------- '

interface NoteSynthesizer {
    + {static} SAMPLE_RATE: int
    + {abstract} synthesize(note: Note, tempo: int, volume: double): double[]
}

interface MusicSynthesizer {
    + {abstract} synthesize(): void
    + {abstract} getSamples(): double[]
    + {abstract} getAudioData(): byte[]
    + {abstract} play(): void
    + {abstract} save(filename: String): void
}

class SimpleMusicSynthesizer implements MusicSynthesizer {
    - {static} DEFAULT_VOLUME: double
    - notes: Iterable<Note>
    - synthesizer: NoteSynthesizer
    - tempo: int
    - samples: double[]

    + SimpleMusicSynthesizer(tempo: int, notes: Iterable<Note>, synthesizer: NoteSynthesizer)
    + synthesize(): void
    + getSamples(): double[]
}

SimpleMusicSynthesizer o-- "*" Note
SimpleMusicSynthesizer o-- "1" NoteSynthesizer

' ------------ '
' Main classes '
' ------------ '

class Example {
    - {static} noteFactory: AbstractNoteFactory
    - {static} noteSynthesizer: NoteSynthesizer
    + {static} main(args: String[]): void
}

class LenSymphony {
    - {static} noteFactory: AbstractNoteFactory
    - {static} noteSynthesizer: NoteSynthesizer
    + LenSymphony()
    + {static} main(args: String[]): void
}

class SimpleNoteFactory implements AbstractNoteFactory {
    + {static} INSTANCE: SimpleNoteFactory
    + SimpleNoteFactory()
    + {static} getInstance(): SimpleNoteFactory
    + createNote(pitch: NotePitch, value: NoteValue): Note
    + createRest(value: NoteValue): Note
    + createDottedNote(note: Note): Note
    + createFermataOn(note: Note): Note
    + createTiedNotes(notes: List<Note>): Note
}

class Rest implements Note {
    - value: NoteValue
    + Rest(value: NoteValue)
    + getFrequency(): double
    + getDuration(tempo: int): int
}

class NoteMusic implements Note {
    - pitch: NotePitch
    - value: NoteValue
    + NoteMusic(pitch: NotePitch, value: NoteValue)
    + getFrequency(): double
    + getDuration(tempo: int): int
}

class PureSoundGenerator implements NoteSynthesizer {
    + {static} INSTANCE: PureSoundGenerator
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

class NoteDoted implements Note {
    - decoratedNote: Note
    + NoteDoted(decoratedNote: Note)
    + getFrequency(): double
    + getDuration(tempo: int): int
}

class TiedNotes implements Note {
    - notes: List<Note>
    + TiedNotes(notes: List<Note>)
    + getFrequency(): double
    + getDuration(tempo: int): int
    + getNotes(): List<Note>
}

class Staff implements Iterable<Note> {
    - notes: List<Note>
    - instrument: Instrument
    + Staff(instrument: Instrument)
    + getInstrument(): Instrument
    + addNote(note: Note): void
    + iterator(): Iterator<Note>
}

class CompositeMusicSynthesizer implements NoteSynthesizer {
    - synthesizers: List<MusicSynthesizer>
    - samples: double[]
    + CompositeMusicSynthesizer(synthesizers: List<MusicSynthesizer>)
    + synthesize(note: Note, tempo: int, volume: double): double[]
    + getSamples(): double[]
}

class Piece {
    - tempo: double
    - staves: List<Staff>
    + Piece(tempo: double, staves: List<Staff>)
    + getTempo(): double
    + getStaves(): List<Staff>
    + iterator(): Iterator<Staff>
}

' Fermata class was referenced but missing; define it '
class Fermata implements Note {
    - decoratedNote: Note
    - DURATION_MULTIPLIER: double
    + Fermata(decoratedNote: Note)
    + getFrequency(): double
    + getDuration(tempo: int): int
}

enum Instrument {
    + {static} VIOLIN
    + {static} GUITAR
    + {static} PIANO
    + {static} FLUTE
    - synthesizer: NoteSynthesizer
    + getSynthesizer(): NoteSynthesizer
}
Instrument o-- "1" NoteSynthesizer : << uses >>

' Decorator base '
abstract class AbstractNoteSynthesizerDecorator implements NoteSynthesizer {
    # decoratedSynthesizer: NoteSynthesizer
    # AbstractNoteSynthesizerDecorator(decoratedSynthesizer: NoteSynthesizer)
}
AbstractNoteSynthesizerDecorator o-- "1" NoteSynthesizer : decoratedSynthesizer

class HarmonicsSynthesizer extends AbstractNoteSynthesizerDecorator {
    - n: int
    + HarmonicsSynthesizer(decorated: NoteSynthesizer, n: int)
}

class ComplexHarmonicsSynthesizer extends AbstractNoteSynthesizerDecorator {
    - n: int
    - h: IntUnaryOperator
    - a: BiFunction<Integer, Double, Double>
    + ComplexHarmonicsSynthesizer(decorated: NoteSynthesizer, n: int, h: IntUnaryOperator, a: BiFunction)
}

class ADSREnvelopeSynthesizer extends AbstractNoteSynthesizerDecorator {
    - attackTime: double
    - decayTime: double
    - sustainLevel: double
    - releaseTime: double
    + ADSREnvelopeSynthesizer(decorated: NoteSynthesizer, attackTime: double, decayTime: double, sustainLevel: double, releaseTime: double)
}

class VibratoSynthesizer extends AbstractNoteSynthesizerDecorator {
    - depth: double
    - speed: double
    + VibratoSynthesizer(decorated: NoteSynthesizer, depth: double, speed: double)
}

class NoiseSynthesizer extends AbstractNoteSynthesizerDecorator {
    - noiseIntensity: double
    - random: Random
    + NoiseSynthesizer(decorated: NoteSynthesizer, noiseIntensity: double)
}

class BassDrumSynthesizer implements NoteSynthesizer {
    + BassDrumSynthesizer()
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

class SnareDrumSynthesizer implements NoteSynthesizer {
    + SnareDrumSynthesizer()
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

class CymbalSynthesizer implements NoteSynthesizer {
    + CymbalSynthesizer()
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

class TriangleSynthesizer implements NoteSynthesizer {
    + TriangleSynthesizer()
    + synthesize(note: Note, tempo: int, volume: double): double[]
}

class TimpaniSynthesizer implements NoteSynthesizer {
    + TimpaniSynthesizer()
    + synthesize(note: Note, tempo: int, volume: double): double[]
}
class XylophoneSynthesizer implements NoteSynthesizer {
    + XylophoneSynthesizer()
    + synthesize(note: Note, tempo: int, volume: double): double[]
}


' Relations/uses '
Example --> AbstractNoteFactory : << uses >>
Example --> MusicXMLSaxParser : << uses >>
Example --> NoteSynthesizer : << uses >>
LenSymphony --> AbstractNoteFactory : << uses >>
LenSymphony --> MusicXMLSaxParser : << uses >>
LenSymphony --> NoteSynthesizer : << uses >>

NoteMusic --> Note : << implements >>
Rest --> Note : << implements >>
TiedNotes --> Note : << implements >>
NoteDoted --> Note : << implements >>
Fermata --> Note : << implements >>

SimpleNoteFactory --> NoteMusic : << creates >>
SimpleNoteFactory --> Rest : << creates >>
SimpleNoteFactory --> NoteDoted : << creates >>
SimpleNoteFactory --> TiedNotes : << creates >>
SimpleNoteFactory --> Fermata : << creates >>

Staff o-- "*" Note
Piece o-- "*" Staff
Instrument --> NoteSynthesizer : << uses >>

' explicit relations to show NoteValue usage '
NoteMusic --> NoteValue : value
Rest --> NoteValue : value
SimpleNoteFactory ..> NoteValue : uses
AbstractNoteFactory ..> NoteValue : uses
TiedNotes ..> NoteValue

NoteDoted o-- Note : decoratedNote

@enduml
```

## Feature list

| Features                                               | Design Pattern(s) (?)       | Author(s) |
|--------------------------------------------------------|-----------------------------|-----------|
| Representation of a note's pitch (name + octave)       |                             |           |
| Representation of a note/silence value                 |                             |           |
| Representation of a musical note                       |                             |           |
| Representation of a silence                            |                             |           |
| Representation of a point on a note                    |                             |           |
| Representation of a tie between notes                  |                             |           |
| Representation of a staff                              |                             |           |
| Traversal of notes/silences in a staff                 |                             |           |
| Representation of a musical piece                      |                             |           |
| Creation of musical elements (notes, silences)         |                             |           |
| Generation of the "pure" sound for a note              |                             |           |
| Addition of harmonics to the sound of a note           |                             |           |
| Application of an ADSR envelope to the sound of a note |                             |           |
| Application of a vibrato to the sound of a note        |                             |           |
| Addition of random noise to the sound of a note        |                             |           |
| Synthesis of the bass drum sound                       |                             |           |
| Synthesis of the snare drum sound                      |                             |           |
| Synthesis of the cymbal sound                          |                             |           |
| Synthesis of the triangle sound                        |                             |           |
| Synthesis of the timpani sound                         |                             |           |
| Synthesis of the xylophone sound                       |                             |           |
| Definition of virtual instruments                      |                             |           |
| Synthesis of the ensemble piece sound                  |                             |           |
| Command line management                                |                             |           |

## Team

This project has been developed by:

- Mathéo Maroille
- Damien Chirez
- Gauthier De Massary
- Alexy Ringard
