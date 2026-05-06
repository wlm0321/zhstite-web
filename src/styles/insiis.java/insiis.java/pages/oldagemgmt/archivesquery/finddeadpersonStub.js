//ODA Generated JavaScript Stub for ArchivesQueryVS.java.finddeadperson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="finddeadpersonStub.js"></script>
function finddeadperson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/archivesquery/FinddeadpersonAction.do?method=finddeadperson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

