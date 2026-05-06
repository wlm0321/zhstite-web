//ODA Generated JavaScript Stub for NewPeopleVS.java.ybcbxy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="ybcbxyStub.js"></script>
function ybcbxy(aac001,aae140,flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/singleinsured/YbcbxyAction.do?method=ybcbxy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

