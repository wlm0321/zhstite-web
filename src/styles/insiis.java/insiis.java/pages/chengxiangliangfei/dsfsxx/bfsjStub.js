//ODA Generated JavaScript Stub for DsbfxxVS.java.bfsj
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="bfsjStub.js"></script>
function bfsj(aac001,dsf001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.dsf001 = dsf001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/chengxiangliangfei/dsbfxx/BfsjAction.do?method=bfsj',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

