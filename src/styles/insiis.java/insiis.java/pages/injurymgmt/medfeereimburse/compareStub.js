//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.compare
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="compareStub.js"></script>
function compare(alc019,alc020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.alc019 = alc019;
  ODA_TRANSMIT_OBJECT.alc020 = alc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/CompareAction.do?method=compare',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

