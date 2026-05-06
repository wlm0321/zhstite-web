//ODA Generated JavaScript Stub for DBTKOldBenfitconfirmVS.java.takeBindingBankCard
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeBindingBankCardStub.js"></script>
function takeBindingBankCard(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/dbtkoldbenfitconfirm/TakeBindingBankCardAction.do?method=takeBindingBankCard',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

