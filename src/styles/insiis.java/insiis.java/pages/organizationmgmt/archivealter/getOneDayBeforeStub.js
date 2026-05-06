//ODA Generated JavaScript Stub for ArchiveAlterVS.java.getOneDayBefore
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOneDayBeforeStub.js"></script>
function getOneDayBefore(aab036,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab036 = aab036;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/GetOneDayBeforeAction.do?method=getOneDayBefore',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

