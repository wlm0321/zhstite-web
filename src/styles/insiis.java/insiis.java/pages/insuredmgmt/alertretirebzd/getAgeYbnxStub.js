//ODA Generated JavaScript Stub for AlertRetireVS.java.getAgeYbnx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAgeYbnxStub.js"></script>
function getAgeYbnx(aac001,yl15,yl15_1,yb,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.yl15 = yl15;
  ODA_TRANSMIT_OBJECT.yl15_1 = yl15_1;
  ODA_TRANSMIT_OBJECT.yb = yb;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/GetAgeYbnxAction.do?method=getAgeYbnx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

