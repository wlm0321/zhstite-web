//ODA Generated JavaScript Stub for ArchiveRegVS.java.getPersonBasePropertyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonBasePropertyInfoStub.js"></script>
function getPersonBasePropertyInfo(idCard,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.idCard = idCard;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivereg/GetPersonBasePropertyInfoAction.do?method=getPersonBasePropertyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

