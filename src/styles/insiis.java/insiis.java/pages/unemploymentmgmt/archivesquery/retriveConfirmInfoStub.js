//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retriveConfirmInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveConfirmInfoStub.js"></script>
function retriveConfirmInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/archivesquery/RetriveConfirmInfoAction.do?method=retriveConfirmInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

