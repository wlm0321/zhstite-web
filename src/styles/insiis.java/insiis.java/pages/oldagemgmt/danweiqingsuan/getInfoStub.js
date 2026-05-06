//ODA Generated JavaScript Stub for DanWeiQingSuanVS.java.getInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInfoStub.js"></script>
function getInfo(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/danweiqingsuan/GetInfoAction.do?method=getInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

