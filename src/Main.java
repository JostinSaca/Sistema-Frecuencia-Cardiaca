//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Sistema sis = new Sistema();
    FrecuenciasCardiacas fc =sis.crearPersona();
    sis.mostrarInformacion(fc);
}
