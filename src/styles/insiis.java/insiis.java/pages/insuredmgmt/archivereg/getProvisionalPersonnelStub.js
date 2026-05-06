//ODA Generated JavaScript Stub for ArchiveRegVS.java.getProvisionalPersonnel
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getProvisionalPersonnelStub.js"></script>
function getProvisionalPersonnel(aac004,aac009,aac006_str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac004 = aac004;
  ODA_TRANSMIT_OBJECT.aac009 = aac009;
  ODA_TRANSMIT_OBJECT.aac006_str = aac006_str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivereg/GetProvisionalPersonnelAction.do?method=getProvisionalPersonnel',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

