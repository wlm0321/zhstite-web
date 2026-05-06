//ODA Generated JavaScript Stub for AllocateYearlyVerifyVS.java.allocateYearlyList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="allocateYearlyListStub.js"></script>
function allocateYearlyList(redto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.redto = redto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/allocateyearlyverify/AllocateYearlyListAction.do?method=allocateYearlyList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

