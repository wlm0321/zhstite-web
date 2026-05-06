//ODA Generated JavaScript Stub for CareerMiddleManVS.java.checkCareerMiddleMan
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkCareerMiddleManStub.js"></script>
function checkCareerMiddleMan(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurealter/CheckCareerMiddleManAction.do?method=checkCareerMiddleMan',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

