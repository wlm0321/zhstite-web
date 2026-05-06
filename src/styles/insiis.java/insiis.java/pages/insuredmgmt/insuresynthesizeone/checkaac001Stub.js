//ODA Generated JavaScript Stub for InsurePayVS.java.checkaac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkaac001Stub.js"></script>
function checkaac001(aac001,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesizeone/Checkaac001Action.do?method=checkaac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

