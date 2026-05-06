//ODA Generated JavaScript Stub for SpendingChangeVS.java.daiyu
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="daiyuStub.js"></script>
function daiyu(hkc001,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hkc001 = hkc001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/spendingchange/DaiyuAction.do?method=daiyu',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

