//ODA Generated JavaScript Stub for UnemploymentRegAlterVS.java.retrieveArchive
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveArchiveStub.js"></script>
function retrieveArchive(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentregalter/RetrieveArchiveAction.do?method=retrieveArchive',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

