//ODA Generated JavaScript Stub for PersonArchiveQueryVS.java.getPersonnelProperty
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelPropertyStub.js"></script>
function getPersonnelProperty(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/nsofz/personarchivequery/GetPersonnelPropertyAction.do?method=getPersonnelProperty',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

