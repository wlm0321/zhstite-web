//ODA Generated JavaScript Stub for ArchivesAlterVS.java.checkTermTime
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkTermTimeStub.js"></script>
function checkTermTime(aac001,eae008,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae008 = eae008;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/archivesalter/CheckTermTimeAction.do?method=checkTermTime',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

