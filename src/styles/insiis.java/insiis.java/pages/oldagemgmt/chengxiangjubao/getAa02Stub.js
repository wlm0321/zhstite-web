//ODA Generated JavaScript Stub for chengxiangjubaoVS.java.getAa02
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAa02Stub.js"></script>
function getAa02(aaa042,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa042 = aaa042;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/chengxiangjubao/GetAa02Action.do?method=getAa02',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

