//ODA Generated JavaScript Stub for EgressHospitalizeVS.java.getKc20
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getKc20Stub.js"></script>
function getKc20(aaz267,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz267 = aaz267;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalize/GetKc20Action.do?method=getKc20',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

