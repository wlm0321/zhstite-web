//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retrieveOldAccountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveOldAccountInfoStub.js"></script>
function retrieveOldAccountInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/archivesquery/RetrieveOldAccountInfoAction.do?method=retrieveOldAccountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

