//ODA Generated JavaScript Stub for PayBack2VS.java.count
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="countStub.js"></script>
function count(aac001,enc010,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.enc010 = enc010;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/payback2/CountAction.do?method=count',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

