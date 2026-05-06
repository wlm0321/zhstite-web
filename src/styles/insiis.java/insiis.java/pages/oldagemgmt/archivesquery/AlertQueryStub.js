//ODA Generated JavaScript Stub for ArchivesQueryVS.java.AlertQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="AlertQueryStub.js"></script>
function AlertQuery(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/archivesquery/AlertQueryAction.do?method=AlertQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

