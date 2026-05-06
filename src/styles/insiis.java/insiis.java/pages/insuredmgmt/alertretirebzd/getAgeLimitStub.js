//ODA Generated JavaScript Stub for AlertRetireVS.java.getAgeLimit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAgeLimitStub.js"></script>
function getAgeLimit(aac001,aac004,aic162,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac004 = aac004;
  ODA_TRANSMIT_OBJECT.aic162 = aic162;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/GetAgeLimitAction.do?method=getAgeLimit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

