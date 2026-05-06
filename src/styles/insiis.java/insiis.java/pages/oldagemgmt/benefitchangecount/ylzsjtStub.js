//ODA Generated JavaScript Stub for BenefitChangeCountVS.java.ylzsjt
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="ylzsjtStub.js"></script>
function ylzsjt(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitchangecount2/YlzsjtAction.do?method=ylzsjt',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

