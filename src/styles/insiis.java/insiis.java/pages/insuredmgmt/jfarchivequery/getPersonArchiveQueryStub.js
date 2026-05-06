//ODA Generated JavaScript Stub for JFArchiveQueryVS.java.getPersonArchiveQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonArchiveQueryStub.js"></script>
function getPersonArchiveQuery(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/jfarchivequery/GetPersonArchiveQueryAction.do?method=getPersonArchiveQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

