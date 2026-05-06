//ODA Generated JavaScript Stub for EspecialDiseaseRegVS.java.updateTelInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="updateTelInfoStub.js"></script>
function updateTelInfo(aac001,eac101,aae014,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac101 = eac101;
  ODA_TRANSMIT_OBJECT.aae014 = aae014;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasereghos/UpdateTelInfoAction.do?method=updateTelInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

