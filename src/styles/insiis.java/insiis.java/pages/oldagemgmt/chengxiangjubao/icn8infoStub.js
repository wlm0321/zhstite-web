//ODA Generated JavaScript Stub for chengxiangjubaoVS.java.icn8info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="icn8infoStub.js"></script>
function icn8info(aac001,enc001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.enc001 = enc001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/chengxiangjubao/Icn8infoAction.do?method=icn8info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

