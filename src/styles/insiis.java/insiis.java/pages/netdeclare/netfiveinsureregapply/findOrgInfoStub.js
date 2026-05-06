//ODA Generated JavaScript Stub for NetFiveInsureregApplyVS.java.findOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOrgInfoStub.js"></script>
function findOrgInfo(eab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netfiveinsureregapply/FindOrgInfoAction.do?method=findOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

