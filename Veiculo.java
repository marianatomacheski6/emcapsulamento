public class Veiculo {
    
    private String placa;
    private String modelo;
    private String ano; 
    private String cor; 
    private String chassi;
    private Responsavel responsavel;
    private Checklist checklist;
    private Seguro seguro;
    private Agendamento agendamento;
    private Orcamento orcamento;

        public String getPlaca(){
            return this.placa;

        }

        public String getModelo(){
            return this.modelo;

        }
        public String getAno(){
            return this.ano;

        }

        public String getCor(){
            return this.cor;

        }

        public String getChassi(){
            return this.chassi;
        }    

            
        public void setPlaca( String placa){
            
            if(placa == "" || placa == null ){
                System.out.println("O veiculo não possui placa");
            } else {
                this.placa = placa;
            }
            
            



        }
            
        public void setModelo( String modelo){
            this.modelo = modelo;

        }

        public void setAno( String ano){
            this.ano = ano;

        }

        public void setCor( String cor){
            this.cor = cor;

        }

        public void setChassi( String chassi){
            this.chassi = chassi;

        }
        // ----------------------------------------------------------

        public Responsavel getResponsavel(){
            return this.responsavel;

        }

        public Checklist getChecklist(){
            return this.checklist;

        }

        public Seguro getSeguro(){
            return this.seguro;

        }

        public Agendamento getAgendamento(){
            return this.agendamento;

        }

        public Orcamento getOrcamento(){
            return this.orcamento;

        }

        public void setResponsavel( Responsavel responsavel){
            this.responsavel = responsavel;
        }
            
        public void setChecklist( Checklist checklist){
            this.checklist = checklist;
        }
        
        public void setSeguro( Seguro seguro){
            this.seguro = seguro;
        }

        public void setAgendamento( Agendamento agendamento){
            this.agendamento = agendamento;
        }


        public void setOrcamento( Orcamento orcamento){
            this.orcamento = orcamento;
        }

}
