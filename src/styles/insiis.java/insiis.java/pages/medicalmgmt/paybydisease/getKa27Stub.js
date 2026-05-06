//ODA Generated JavaScript Stub for PayByDiseaseVS.java.getKa27
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKa27Stub.js"></script>
function getKa27(aka120,ake001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aka120 = aka120;
  ODA_TRANSMIT_OBJECT.ake001 = ake001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/paybydisease/GetKa27Action.do?method=getKa27',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

