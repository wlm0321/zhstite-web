//ODA Generated JavaScript Stub for BenefitConfirmVS.java.checkCollectIsSequential
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkCollectIsSequentialStub.js"></script>
function checkCollectIsSequential(aac001,aaz001,alc020,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.alc020 = alc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/benefitconfirm/CheckCollectIsSequentialAction.do?method=checkCollectIsSequential',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

