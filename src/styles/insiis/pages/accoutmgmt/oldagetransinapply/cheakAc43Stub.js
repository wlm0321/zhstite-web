//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.cheakAc43
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="cheakAc43Stub.js"></script>
function cheakAc43(aae041,aae042,aae140,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/CheakAc43Action.do?method=cheakAc43',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

