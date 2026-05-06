//ODA Generated JavaScript Stub for AlertRetireVS.java.getAgebj
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAgebjStub.js"></script>
function getAgebj(aac001,aac004,aic162,ybnx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac004 = aac004;
  ODA_TRANSMIT_OBJECT.aic162 = aic162;
  ODA_TRANSMIT_OBJECT.ybnx = ybnx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/GetAgebjAction.do?method=getAgebj',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

