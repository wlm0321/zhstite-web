//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retrieveUnEMPHisPayInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveUnEMPHisPayInfoStub.js"></script>
function retrieveUnEMPHisPayInfo(aac001,start,limit,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/archivesquery/RetrieveUnEMPHisPayInfoAction.do?method=retrieveUnEMPHisPayInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

