//ODA Generated JavaScript Stub for JgMedFundTransinRegVS.java.repeatcheck
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="repeatcheckStub.js"></script>
function repeatcheck(parm,aac003,ead041,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.parm = parm;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.ead041 = ead041;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/jgmedfundtransinreg/RepeatcheckAction.do?method=repeatcheck',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

