//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retrieveRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveRegInfoStub.js"></script>
function retrieveRegInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/archivesquery/RetrieveRegInfoAction.do?method=retrieveRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

