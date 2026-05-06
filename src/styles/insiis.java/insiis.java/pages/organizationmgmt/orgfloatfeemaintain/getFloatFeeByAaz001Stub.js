//ODA Generated JavaScript Stub for OrgFloatFeeMaintainVS.java.getFloatFeeByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFloatFeeByAaz001Stub.js"></script>
function getFloatFeeByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/orgfloatfeemaintain/GetFloatFeeByAaz001Action.do?method=getFloatFeeByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

