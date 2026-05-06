//ODA Generated JavaScript Stub for BalanceAccountylVS.java.balanSaveyl
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="balanSaveylStub.js"></script>
function balanSaveyl(aaz001,aae002,operate,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.operate = operate;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/balanceaccount/BalanSaveylAction.do?method=balanSaveyl',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

