//ODA Generated JavaScript Stub for RelocationVS.java.getHisPatientInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHisPatientInfoStub.js"></script>
function getHisPatientInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/relocation/GetHisPatientInfoAction.do?method=getHisPatientInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

