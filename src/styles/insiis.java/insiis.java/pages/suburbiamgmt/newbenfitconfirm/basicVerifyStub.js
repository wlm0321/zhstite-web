//ODA Generated JavaScript Stub for BenefitConfirmVS.java.basicVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="basicVerifyStub.js"></script>
function basicVerify(aac001,aac006,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac006 = aac006;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/newbenefitconfirm/BasicVerifyAction.do?method=basicVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

