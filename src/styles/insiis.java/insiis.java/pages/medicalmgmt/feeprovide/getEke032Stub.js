//ODA Generated JavaScript Stub for FeeProvideVS.java.getEke032
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEke032Stub.js"></script>
function getEke032(aac001,aae001,lx,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.lx = lx;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/feeprovide/GetEke032Action.do?method=getEke032',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

