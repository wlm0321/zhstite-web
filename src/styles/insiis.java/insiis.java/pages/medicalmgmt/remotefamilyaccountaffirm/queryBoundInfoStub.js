//ODA Generated JavaScript Stub for RemoteFamilyAccountAffirmVS.java.queryBoundInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryBoundInfoStub.js"></script>
function queryBoundInfo(aae135,aac003,aae100,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.aae100 = aae100;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/remotefamilyaccountaffirm/QueryBoundInfoAction.do?method=queryBoundInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

