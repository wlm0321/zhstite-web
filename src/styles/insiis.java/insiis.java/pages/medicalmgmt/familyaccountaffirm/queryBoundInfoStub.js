//ODA Generated JavaScript Stub for FamilyAccountAffirmVS.java.queryBoundInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryBoundInfoStub.js"></script>
function queryBoundInfo(aac001,aae100,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae100 = aae100;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familyaccountaffirm/QueryBoundInfoAction.do?method=queryBoundInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

