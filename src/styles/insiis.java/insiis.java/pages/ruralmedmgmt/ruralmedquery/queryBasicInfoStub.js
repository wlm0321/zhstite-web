//ODA Generated JavaScript Stub for RuralMedQueryVS.java.queryBasicInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryBasicInfoStub.js"></script>
function queryBasicInfo(aac003,aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedquery/QueryBasicInfoAction.do?method=queryBasicInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

