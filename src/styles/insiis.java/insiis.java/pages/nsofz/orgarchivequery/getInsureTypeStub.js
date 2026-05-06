//ODA Generated JavaScript Stub for OrgArchiveQueryVS.java.getInsureType
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsureTypeStub.js"></script>
function getInsureType(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/nsofz/orgarchivequery/GetInsureTypeAction.do?method=getInsureType',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

