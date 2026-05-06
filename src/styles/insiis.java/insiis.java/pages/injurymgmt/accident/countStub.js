//ODA Generated JavaScript Stub for AccidentVS.java.count
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="countStub.js"></script>
function count(elc055,alc178,elc056,elc057,elc058,elc059,aaz127,elc063,elc064,elc065,elc066,elc067,elc068,elc075,elc090,elc091,elc093,elc094,elc096,elc097,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.elc055 = elc055;
  ODA_TRANSMIT_OBJECT.alc178 = alc178;
  ODA_TRANSMIT_OBJECT.elc056 = elc056;
  ODA_TRANSMIT_OBJECT.elc057 = elc057;
  ODA_TRANSMIT_OBJECT.elc058 = elc058;
  ODA_TRANSMIT_OBJECT.elc059 = elc059;
  ODA_TRANSMIT_OBJECT.aaz127 = aaz127;
  ODA_TRANSMIT_OBJECT.elc063 = elc063;
  ODA_TRANSMIT_OBJECT.elc064 = elc064;
  ODA_TRANSMIT_OBJECT.elc065 = elc065;
  ODA_TRANSMIT_OBJECT.elc066 = elc066;
  ODA_TRANSMIT_OBJECT.elc067 = elc067;
  ODA_TRANSMIT_OBJECT.elc068 = elc068;
  ODA_TRANSMIT_OBJECT.elc075 = elc075;
  ODA_TRANSMIT_OBJECT.elc090 = elc090;
  ODA_TRANSMIT_OBJECT.elc091 = elc091;
  ODA_TRANSMIT_OBJECT.elc093 = elc093;
  ODA_TRANSMIT_OBJECT.elc094 = elc094;
  ODA_TRANSMIT_OBJECT.elc096 = elc096;
  ODA_TRANSMIT_OBJECT.elc097 = elc097;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/accident/CountAction.do?method=count',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

