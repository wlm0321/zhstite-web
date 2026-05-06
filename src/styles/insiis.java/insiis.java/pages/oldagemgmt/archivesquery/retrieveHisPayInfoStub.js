//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retrieveHisPayInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveHisPayInfoStub.js"></script>
function retrieveHisPayInfo(aac001,eaz047,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eaz047 = eaz047;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/archivesquery/RetrieveHisPayInfoAction.do?method=retrieveHisPayInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

