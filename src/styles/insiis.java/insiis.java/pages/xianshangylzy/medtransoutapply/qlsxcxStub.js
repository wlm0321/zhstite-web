//ODA Generated JavaScript Stub for EndInsure_xsVS.java.qlsxcx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="qlsxcxStub.js"></script>
function qlsxcx(aga001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aga001 = aga001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/terminatereg/QlsxcxAction.do?method=qlsxcx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
} 

