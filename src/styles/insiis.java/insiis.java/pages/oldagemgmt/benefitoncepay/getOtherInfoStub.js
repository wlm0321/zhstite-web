//ODA Generated JavaScript Stub for BenefitOncePayVS.java.getOtherInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOtherInfoStub.js"></script>
function getOtherInfo(aac003,aae135,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepay/GetOtherInfoAction.do?method=getOtherInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

