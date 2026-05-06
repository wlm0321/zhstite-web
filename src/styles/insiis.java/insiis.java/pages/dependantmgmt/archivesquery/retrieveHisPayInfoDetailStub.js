//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retrieveHisPayInfoDetail
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveHisPayInfoDetailStub.js"></script>
function retrieveHisPayInfoDetail(aac001,eaz047,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eaz047 = eaz047;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/archivesquery/RetrieveHisPayInfoDetailAction.do?method=retrieveHisPayInfoDetail',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

