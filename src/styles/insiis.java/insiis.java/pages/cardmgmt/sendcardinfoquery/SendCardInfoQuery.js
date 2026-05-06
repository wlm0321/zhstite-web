function findPersonInfo(response){
     var aac001 = response.aac001; 
     var aae135 = response.aae135;
     document.all.aac001.value=aac001;
     document.all.aae135.value=aae135;
}
	function query(){
	    var eab001 = document.all.eab001.value;
	    var aae135 = document.all.aae135.value;
	    var eaz117 = document.all.eaz117.value;
	    var eac113 = document.all.eac113.value;
	    var eac116 = document.all.eac116.value;
	    var eaz044 = document.all.eaz044.value;
	    getSendCardInfo(eab001,aae135,eaz117,eac113,eac116,eaz044,getSendCardInfoSuccess,null);
	}
	function getSendCardInfoSuccess(response){
		var ab02Store=Ext.getCmp("ab02").store;
	    var ab02Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  		  	ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.aac004=response.data[i].aac004;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  			ab02Data[i].data.eac115=response.data[i].eac115;
  			ab02Data[i].data.eac116=response.data[i].eac116;
            ab02Data[i].data.eaz117=response.data[i].eaz117;
            ab02Data[i].data.eaz044=response.data[i].eaz044;
            ab02Data[i].data.eaz045=response.data[i].eaz045;
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
	}
	function compute(){}
	function clear(){
	  odin.reset();
	}
    function save(){}

