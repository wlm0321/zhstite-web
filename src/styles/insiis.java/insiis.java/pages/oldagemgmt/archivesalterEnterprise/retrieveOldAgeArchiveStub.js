//ODA Generated JavaScript Stub for ArchivesAlterEnterpriseVS.java.retrieveOldAgeArchive
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveOldAgeArchiveStub.js"></script>
function retrieveOldAgeArchive(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ArchivesAlterEnterprise/RetrieveOldAgeArchiveAction.do?method=retrieveOldAgeArchive',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

