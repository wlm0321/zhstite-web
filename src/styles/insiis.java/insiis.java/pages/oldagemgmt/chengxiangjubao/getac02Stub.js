//ODA Generated JavaScript Stub for chengxiangjubaoVS.java.getac02
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getac02Stub.js"></script>
function getac02(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/chengxiangjubao/Getac02Action.do?method=getac02',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

