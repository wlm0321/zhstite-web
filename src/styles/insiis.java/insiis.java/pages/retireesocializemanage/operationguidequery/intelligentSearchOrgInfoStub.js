//ODA Generated JavaScript Stub for OperationGuideQueryVS.java.intelligentSearchOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="intelligentSearchOrgInfoStub.js"></script>
function intelligentSearchOrgInfo(start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/operationguidequery/IntelligentSearchOrgInfoAction.do?method=intelligentSearchOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

