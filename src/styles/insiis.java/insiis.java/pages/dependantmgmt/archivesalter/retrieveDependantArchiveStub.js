//ODA Generated JavaScript Stub for ArchivesAlterVS.java.retrieveDependantArchive
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveDependantArchiveStub.js"></script>
function retrieveDependantArchive(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/archivesalter/RetrieveDependantArchiveAction.do?method=retrieveDependantArchive',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

