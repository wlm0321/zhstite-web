//ODA Generated JavaScript Stub for FamilyAccountAffirmVS.java.queryBoundInfo1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryBoundInfo1Stub.js"></script>
function queryBoundInfo1(aac002,aae100,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  ODA_TRANSMIT_OBJECT.aae100 = aae100;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familyaccountaffirm/QueryBoundInfo1Action.do?method=queryBoundInfo1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

